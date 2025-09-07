package transformer;

import ast.ASTNode;

public class ControlFlowSimplifier {
    public static ASTNode simplify(ASTNode root) {
        // مثال: while+switch -> if/else
        for (ASTNode child : root.children) {
            simplify(child);
        }
        // در این نسخه ساده، شبیه‌سازی است، می‌توانی الگوریتم واقعی اضافه کنی
        return root;
    }
}

