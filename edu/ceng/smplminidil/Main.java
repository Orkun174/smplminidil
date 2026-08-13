package edu.ceng.smplminidil;

import java.nio.file.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) throws Exception {

        String source;
        
        source = Files.readString(Path.of("ornek.min")); 
        
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.scan();

        Parser parser = new Parser(tokens);
        List<Stmt> program = parser.parseProgram();

        Interpreter interpreter = new Interpreter();
        interpreter.execute(program);
    }
}