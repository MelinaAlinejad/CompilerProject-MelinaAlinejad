package transformer;

import ast.ASTNode;

import java.util.HashMap;
import java.util.Random;

public class Renamer {
    private static HashMap<String, String> renameMap = new HashMap<>();
    private static int counter = 1;
    private static final String CHAR_POOL = "abcdefghijklmnopqrstuvwxyz";

    // تولید نام تصادفی کوتاه (v1, v2, f1, ...)
    private static String generateName(String prefix) {
        return prefix + counter++;
    }

    public static ASTNode rename(ASTNode root) {
        if (root.value != null) {
            // اگر قبلاً این نام تغییر کرده، همان نام را استفاده کن
            if (renameMap.containsKey(root.value)) {
                root.value = renameMap.get(root.value);
            } else {
                // تعیین prefix براساس نوع node
                String prefix = "v"; // پیش‌فرض متغیر
                if ("FUNC_DECL".equals(root.type)) prefix = "f";

                String newName = generateName(prefix);
                renameMap.put(root.value, newName);
                root.value = newName;
            }
        }

        for (ASTNode child : root.children) {
            rename(child);
        }
        return root;
    }
}



//package transformer;
//
//import ast.ASTNode;
//import java.util.HashMap;
//
//public class Renamer {
//    private static HashMap<String, String> renameMap = new HashMap<>();
//    static {
//        renameMap.put("var1", "x");
//        renameMap.put("var2", "y");
//        renameMap.put("obf_result", "total");
//        renameMap.put("fxz", "sum");
//    }
//
//    public static ASTNode rename(ASTNode root) {
//        if (root.value != null && renameMap.containsKey(root.value)) {
//            root.value = renameMap.get(root.value);
//        }
//        for (ASTNode child : root.children) {
//            rename(child);
//        }
//        return root;
//    }
//}
