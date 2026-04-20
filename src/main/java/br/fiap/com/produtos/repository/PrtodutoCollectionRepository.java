package br.fiap.com.produtos.repository;

import br.fiap.com.produtos.model.Produto;

import javax.swing.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Vector;

public class PrtodutoCollectionRepository {

    private static List<Produto> produtos;

    static{
        produtos= new Vector<>();

        Produto celular = new Produto();

        celular.setNome("Iphone 17");
        celular.setDescricao("Celular da apple");
        celular.setCategoria(CategoriaCollectionRepository.findById(2L));
        celular.setDataCadastro(LocalDate.now());
        celular.setPreco(BigDecimal.valueOf(11000));

        save (celular);

    }
    public static Produto save(Produto produto){
        if (!produtos.contains(produto)){
            produto.setId((long)produtos.size()+1);
            produtos.add(produto);

            return produto;
        }else {
            JOptionPane.showMessageDialog(null, "Ja existe esse produto");
        return null;
        }
    }
}
