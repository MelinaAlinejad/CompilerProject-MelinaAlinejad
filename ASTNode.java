package ast;

import java.util.ArrayList;
import java.util.List;

public class ASTNode {
    public String type;
    public String value;
    public List<ASTNode> children;

    public ASTNode(String type) {
        this.type = type;
        this.children = new ArrayList<>();
    }

    public ASTNode(String type, String value) {
        this.type = type;
        this.value = value;
        this.children = new ArrayList<>();
    }

    public void addChild(ASTNode child) {
        children.add(child);
    }

    public void printTree(String indent) {
        System.out.println(indent + type + (value != null ? "(" + value + ")" : ""));
        for (ASTNode child : children) {
            child.printTree(indent + "  ");
        }
    }
}
