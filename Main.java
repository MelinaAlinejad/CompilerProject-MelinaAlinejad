import parser.MiniCLexer;
import parser.MiniCParser;
import ast.ASTNode;
import transformer.DeadCodeEliminator;
import transformer.Renamer;
import transformer.ControlFlowSimplifier;
import transformer.ExpressionSimplifier;
import transformer.CodeGenerator;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Main {
    public static void main(String[] args) throws Exception {
        // مسیر فایل ورودی
        FileInputStream fis = new FileInputStream("C:\\Users\\aminnet\\Desktop\\project2\\input\\obfuscated.mc");
        MiniCLexer lexer = new MiniCLexer(fis);
        MiniCParser parser = new MiniCParser(lexer);

        // پارس کردن AST
        ASTNode ast = parser.parseProgram();

        // اعمال تکنیک‌های De-obfuscation
        ast = DeadCodeEliminator.eliminate(ast);
        ast = Renamer.rename(ast);
        ast = ControlFlowSimplifier.simplify(ast);
        ast = ExpressionSimplifier.simplify(ast);

        // تولید فایل خروجی cleaned.mc
        try (FileOutputStream fos = new FileOutputStream("C:\\Users\\aminnet\\Desktop\\project2\\output\\cleaned.mc")) {
            CodeGenerator.generate(ast, fos);
        }

        System.out.println("De-obfuscation کامل شد!");
        ast.printTree("");
    }
}
