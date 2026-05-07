package com.github.agpsm.projetoheranca.ui;
import com.github.agpsm.projetoheranca.core.Pessoa;
import com.github.agpsm.projetoheranca.core.Estudante;

public class Sistema {
    public static void main(String[] args) {

        Pessoa cadastro[] = new Pessoa[5];
        cadastro[0] = new Pessoa("agathapaiva@gmail.com","Agatha", "219456543");
        cadastro[1] = new Pessoa ("maria@gmai.com", "Maria", "123465698");
        cadastro[2] = new Pessoa ("pedro@gmail.com","Pedro", "23464859");
        cadastro[3] = new Pessoa ("jose@gmail.com", "Jose", "2133456456");
        cadastro[4] = new Pessoa ("joao@gmail.com","João", "2342664859");

        for (Pessoa p: cadastro) {
            System.out.println(p.toString());
        }



    }
}
