package transformer;

import ast.ASTNode;

public class ExpressionSimplifier {
    public static ASTNode simplify(ASTNode root) {
        if ("ADD".equals(root.type) && root.children.size() == 2) {
            ASTNode left = root.children.get(0);
            ASTNode right = root.children.get(1);
            if ("INT_NODE".equals(left.type) && "INT_NODE".equals(right.type)) {
                int sum = Integer.parseInt(left.value) + Integer.parseInt(right.value);
                return new ASTNode("INT_NODE", String.valueOf(sum));
            }
        }
        for (int i = 0; i < root.children.size(); i++) {
            root.children.set(i, simplify(root.children.get(i)));
        }
        return root;
    }
}
