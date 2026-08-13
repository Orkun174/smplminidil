package edu.ceng.smplminidil;

import java.util.List;

interface Stmt {
}

class Var implements Stmt {
    final String name;
    final Expr value;

    Var(String name, Expr value) {
        this.name = name;
        this.value = value;
    }
}

class Assign implements Stmt {
    final String name;
    final Expr value;

    Assign(String name, Expr value) {
        this.name = name;
        this.value = value;
    }
}

class Print implements Stmt {
    final Expr value;

    Print(Expr value) {
        this.value = value;
    }
}

class Block implements Stmt {
    final List<Stmt> statements;

    Block(List<Stmt> statements) {
        this.statements = statements;
    }
}

class If implements Stmt {
    final Expr condition;
    final Block thenBlk;
    final Block elseBlk;

    If(Expr condition, Block thenBlk, Block elseBlk) {
        this.condition = condition;
        this.thenBlk = thenBlk;
        this.elseBlk = elseBlk;
    }
}

class While implements Stmt {
    final Expr condition;
    final Block body;

    While(Expr condition, Block body) {
        this.condition = condition;
        this.body = body;
    }
}

class For implements Stmt {
    final Stmt init;
    final Expr condition;
    final Stmt step;
    final Block body;

    For(Stmt init, Expr condition, Stmt step, Block body) {
        this.init = init;
        this.condition = condition;
        this.step = step;
        this.body = body;
    }
}