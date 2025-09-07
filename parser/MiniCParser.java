package parser;

import ast.ASTNode;

public class MiniCParser {
    private MiniCLexer lexer;

    public MiniCParser(MiniCLexer lexer) {
        this.lexer = lexer;
    }

    public ASTNode parseProgram() {
        ASTNode program = new ASTNode("PROGRAM");

        // مثال: تابع sum(int a, int b)
        ASTNode func = new ASTNode("FUNC_DECL", "sum");
        ASTNode type = new ASTNode("TYPE", "int");
        ASTNode paramA = new ASTNode("PARAM", "a");
        ASTNode paramB = new ASTNode("PARAM", "b");
        ASTNode paramList = new ASTNode("PARAMS");
        paramList.addChild(paramA);
        paramList.addChild(paramB);

        ASTNode block = new ASTNode("BLOCK");
        ASTNode ret = new ASTNode("RETURN");
        ASTNode addExpr = new ASTNode("ADD");
        addExpr.addChild(new ASTNode("ID_NODE", "a"));
        addExpr.addChild(new ASTNode("ID_NODE", "b"));
        ret.addChild(addExpr);
        block.addChild(ret);

        func.addChild(type);
        func.addChild(paramList);
        func.addChild(block);

        program.addChild(func);

        return program;
    }
}
