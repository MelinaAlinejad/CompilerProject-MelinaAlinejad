package transformer;

import ast.ASTNode;
import java.io.OutputStream;
import java.io.PrintWriter;

public class CodeGenerator {

    public static void generate(ASTNode root, OutputStream os) {
        PrintWriter writer = new PrintWriter(os); // درست: OutputStream
        generateNode(root, writer, 0);
        writer.flush();
    }

    private static void generateNode(ASTNode node, PrintWriter writer, int indent) {
        String ind = "  ".repeat(indent);
        switch (node.type) {
            case "PROGRAM":
                for (ASTNode child : node.children) generateNode(child, writer, indent);
                break;
            case "FUNC_DECL":
                writer.print(ind + "int " + node.value + "(");
                ASTNode params = node.children.get(1);
                for (int i = 0; i < params.children.size(); i++) {
                    writer.print("int " + params.children.get(i).value);
                    if (i < params.children.size() - 1) writer.print(", ");
                }
                writer.println(") {");
                generateNode(node.children.get(2), writer, indent + 1); // block
                writer.println(ind + "}");
                break;
            case "BLOCK":
                for (ASTNode child : node.children) generateNode(child, writer, indent);
                break;
            case "RETURN":
                writer.print(ind + "return ");
                ASTNode expr = node.children.get(0);
                if ("ADD".equals(expr.type)) {
                    writer.print(expr.children.get(0).value + " + " + expr.children.get(1).value);
                } else {
                    writer.print(expr.value);
                }
                writer.println(";");
                break;
            default:
                // در صورت نیاز: سایر انواع AST
                break;
        }
    }
}
