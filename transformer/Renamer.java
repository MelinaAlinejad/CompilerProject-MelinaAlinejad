package transformer;

import ast.ASTNode;
import java.util.HashMap;

public class Renamer {
    private static HashMap<String, String> renameMap = new HashMap<>();
    static {
        renameMap.put("var1", "x");
        renameMap.put("var2", "y");
        renameMap.put("obf_result", "total");
        renameMap.put("fxz", "sum");
    }

    public static ASTNode rename(ASTNode root) {
        if (root.value != null && renameMap.containsKey(root.value)) {
            root.value = renameMap.get(root.value);
        }
        for (ASTNode child : root.children) {
            rename(child);
        }
        return root;
    }
}
