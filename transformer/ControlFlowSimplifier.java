package transformer;

import ast.ASTNode;
import java.util.ArrayList;
import java.util.List;

public class ControlFlowSimplifier {

    public static ASTNode simplify(ASTNode root) {
        // بازگشتی روی فرزندان
        for (int i = 0; i < root.children.size(); i++) {
            root.children.set(i, simplify(root.children.get(i)));
        }

        // تبدیل while + switch → if/else
        if ("WHILE".equals(root.type)) {
            for (ASTNode child : root.children) {
                if ("SWITCH".equals(child.type)) {
                    List<ASTNode> ifElseNodes = new ArrayList<>();
                    for (ASTNode caseNode : child.children) {
                        ASTNode ifNode = new ASTNode("IF");
                        // شرط ساده: selector == caseValue
                        ASTNode cond = new ASTNode("COND", caseNode.value);
                        ifNode.addChild(cond);
                        // block
                        ASTNode block = new ASTNode("BLOCK");
                        for (ASTNode stmt : caseNode.children) {
                            block.addChild(stmt);
                        }
                        ifNode.addChild(block);
                        ifElseNodes.add(ifNode);
                    }
                    // جایگزین switch با لیست if/else
                    root.children.remove(child);
                    root.children.addAll(ifElseNodes);
                    break; // فقط یک switch در while
                }
            }
        }

        return root;
    }
}
