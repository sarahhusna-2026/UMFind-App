/*
- Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
- Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UMFind;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ItemWhereaboutStore {

    public static class WalkInContact {
        public final String studentName;
        public final String matricsId;
        public final String phoneNumber;

        public WalkInContact(String studentName, String matricsId, String phoneNumber) {
            this.studentName = studentName == null ? "" : studentName.trim();
            this.matricsId = matricsId == null ? "" : matricsId.trim().toUpperCase();
            this.phoneNumber = phoneNumber == null ? "" : phoneNumber.trim();
        }
    }

    private static final Map<Integer, String> WHEREABOUT_BY_ITEM_ID = new HashMap<>();
    private static final Set<Integer> ADMIN_ENTERED_ITEM_IDS = new HashSet<>();
    private static final Map<Integer, WalkInContact> WALKIN_CONTACT_BY_ITEM_ID = new HashMap<>();

    public static void setWhereabout(int itemID, String whereabout) {
        if (whereabout == null || whereabout.trim().isEmpty()) {
            return;
        }
        WHEREABOUT_BY_ITEM_ID.put(itemID, whereabout.trim().toLowerCase());
    }

    public static String getWhereabout(ItemReport item) {
        if (item == null) {
            return "center";
        }
        String saved = WHEREABOUT_BY_ITEM_ID.get(item.getItemID());
        if (saved != null && !saved.isEmpty()) {
            return saved;
        }
        // Default: user-submitted FOUND items start at "founder"; everything else at "center"
        if ("FOUND".equalsIgnoreCase(item.getReportType()) && !isAdminEntered(item.getItemID())) {
            return "founder";
        }
        return "center";
    }

    public static void registerUserFoundItem(int itemID) {
        WHEREABOUT_BY_ITEM_ID.put(itemID, "founder");
    }

    public static void registerAdminItem(int itemID, String studentName, String matricsId, String phoneNumber) {
        ADMIN_ENTERED_ITEM_IDS.add(itemID);
        WHEREABOUT_BY_ITEM_ID.put(itemID, "center");
        WALKIN_CONTACT_BY_ITEM_ID.put(itemID, new WalkInContact(studentName, matricsId, phoneNumber));
    }

    public static boolean isAdminEntered(int itemID) {
        return ADMIN_ENTERED_ITEM_IDS.contains(itemID);
    }

    public static WalkInContact getWalkInContact(int itemID) {
        return WALKIN_CONTACT_BY_ITEM_ID.get(itemID);
    }

    public static void removeItem(int itemID) {
        WHEREABOUT_BY_ITEM_ID.remove(itemID);
        ADMIN_ENTERED_ITEM_IDS.remove(itemID);
        WALKIN_CONTACT_BY_ITEM_ID.remove(itemID);
    }
}