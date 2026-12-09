/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
*/
package UMFind;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class GoodDeedsStore {
    
    public static final int POINTS_PER_RETURNED_FOUND_ITEM = 100;
    
    private static final Map<String, Integer> POINTS_BY_MATRIC = new HashMap<>();
    private static final Set<Integer> RETURNED_FOUND_ITEMS = new HashSet<>();
    private static final Set<Integer> ADMIN_APPROVED_RETURNS = new HashSet<>();
    private static final Set<Integer> AWARDED_ITEM_IDS = new HashSet<>();
    
    private static String normalizeKey(String key) {
        return key == null ? "" : key.trim().toUpperCase();
    }
    
    // Call when a user marks a found item as RETURNED in MyReportFrame
    public static void markReturnedByUser(int itemID) {
        RETURNED_FOUND_ITEMS.add(itemID);
    }
    
    public static boolean isReturnedByUser(int itemID) {
        return RETURNED_FOUND_ITEMS.contains(itemID);
    }
    
    public static boolean isAdminApproved(int itemID) {
        return ADMIN_APPROVED_RETURNS.contains(itemID);
    }
    
    // Call specifically when the admin approves a claim in the Admin Panel
    public static boolean approveClaimAndAwardPoints(Claim claim, ReportManager reportManager) {
        if (claim == null) {
            return false;
        }
        return approveReturnAndAwardPoints(claim.getItemID(), reportManager);
    }
    
    // Awards 100 points once per returned FOUND item upon admin claim approval
    public static boolean approveReturnAndAwardPoints(int itemID, ReportManager reportManager) {
        
        if (reportManager == null || AWARDED_ITEM_IDS.contains(itemID)
                || ItemWhereaboutStore.isAdminEntered(itemID)) {
            return false;
        }
        ItemReport item = reportManager.findByID(itemID);
        if (item == null || !"FOUND".equalsIgnoreCase(item.getReportType())) {
            return false;
        }
        boolean returned = "RETURNED".equalsIgnoreCase(item.getStatus())
                || RETURNED_FOUND_ITEMS.contains(itemID);
        if (!returned) {
            return false;
        }
        ADMIN_APPROVED_RETURNS.add(itemID);
        AWARDED_ITEM_IDS.add(itemID);
        
        String finderRaw = item.getReportedBy();
        String finderMatricKey = normalizeKey(finderRaw);
        
        if (!finderMatricKey.isEmpty() && !isAdminUser(finderRaw, finderMatricKey)) {
            int current = POINTS_BY_MATRIC.getOrDefault(finderMatricKey, 0);
            POINTS_BY_MATRIC.put(finderMatricKey, current + POINTS_PER_RETURNED_FOUND_ITEM);
        }
        return true;
    }
    
    public static int getPoints(String matricOrKey) {
        String key = normalizeKey(matricOrKey);
        if (key.isEmpty()) {
            return 0;
        }
        return POINTS_BY_MATRIC.getOrDefault(key, 0);
    }
    
    private static boolean isAdminUser(String rawKey, String normalizedKey) {
        if (UMFindApp.userManager == null) {
            return false;
        }
        for (int i = 0; i < UMFindApp.userManager.getUserCount(); i++) {
            User u = UMFindApp.userManager.getUserAt(i);
            if (u == null || !"ADMIN".equalsIgnoreCase(u.getRole())) {
                continue;
            }
            String uMatric = u.getMatricNumber() == null ? "" : u.getMatricNumber().trim().toUpperCase();
            String uName = u.getName() == null ? "" : u.getName().trim().toUpperCase();
            String uUsername = u.getUsername() == null ? "" : u.getUsername().trim().toUpperCase();
            
            if ((!uMatric.isEmpty() && uMatric.equals(normalizedKey))
                    || (!uName.isEmpty() && uName.equals(normalizedKey))
                    || (!uUsername.isEmpty() && uUsername.equals(normalizedKey))
                    || (rawKey != null && u.getName() != null && rawKey.trim().equalsIgnoreCase(u.getName().trim()))) {
                return true;
            }
        }
        return false;
    }
}
