package transformer;

import ast.ASTNode;

public class DeadCodeEliminator {
    public static ASTNode eliminate(ASTNode root) {
        root.children.removeIf(child -> "VAR_DECL".equals(child.type) && child.children.size() < 2);
        for (ASTNode child : root.children) {
            eliminate(child);
        }
        return root;
    }
}
