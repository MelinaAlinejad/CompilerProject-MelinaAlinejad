package transformer;

import ast.ASTNode;

public class ExpressionSimplifier {

    public static ASTNode simplify(ASTNode root) {
        // بازگشتی روی فرزندان
        for (int i = 0; i < root.children.size(); i++) {
            root.children.set(i, simplify(root.children.get(i)));
        }

        // ساده‌سازی ADD دو عدد صحیح
        if ("ADD".equals(root.type) && root.children.size() == 2) {
            ASTNode left = root.children.get(0);
            ASTNode right = root.children.get(1);
            if ("INT_NODE".equals(left.type) && "INT_NODE".equals(right.type)) {
                int sum = Integer.parseInt(left.value) + Integer.parseInt(right.value);
                return new ASTNode("INT_NODE", String.valueOf(sum));
            }
        }

        // ساده‌سازی SUBTRACT a - (-b) → ADD a + b
        if ("SUBTRACT".equals(root.type) && root.children.size() == 2) {
            ASTNode left = root.children.get(0);
            ASTNode right = root.children.get(1);
            if ("NEGATE".equals(right.type) && right.children.size() == 1) {
                ASTNode newAdd = new ASTNode("ADD");
                newAdd.addChild(left);
                newAdd.addChild(right.children.get(0));
                return newAdd;
            }
        }

        // ساده‌سازی MULTIPLY x * 1 → x
        if ("MULTIPLY".equals(root.type) && root.children.size() == 2) {
            ASTNode left = root.children.get(0);
            ASTNode right = root.children.get(1);
            if (("INT_NODE".equals(left.type) && "1".equals(left.value))) return right;
            if (("INT_NODE".equals(right.type) && "1".equals(right.value))) return left;
        }

        return root;
    }
}
