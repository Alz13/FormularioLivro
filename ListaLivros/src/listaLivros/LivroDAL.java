/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listaLivros;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author Alexandre e aguiar
 */
public class LivroDAL {

    private static Connection con;
    private static ResultSet rsnav;

    public static void conecta(String _bd) {
        Erro.setError(false);
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            con = DriverManager.getConnection("jdbc:ucanaccess://" + _bd);
        } catch (Exception e) {
            Erro.setError(e.getMessage());
        }
    }

    public static void desconecta() {
        try {
            con.close();
        } catch (Exception e) {
            Erro.setError(e.getMessage());
        }
    }

    public static void geraRS() {
        Erro.setError(false);
        try {
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);
            rsnav = st.executeQuery("SELECT * FROM TabLivros where ano = '" + Livro.getAnoEdicao() + "'");
        } catch (Exception e) {
            Erro.setError(e.getMessage());
            return;
        }
    }

    public static void getLivro() {

        Erro.setError(false);
        try {

            if (rsnav.next()) {
                Livro.setTitulo(rsnav.getString("titulo"));
                Livro.setAutor(rsnav.getString("autor"));
                Livro.setEditora(rsnav.getString("editora"));
                Livro.setAnoEdicao(rsnav.getString("ano"));
                Livro.setLocalizacao(rsnav.getString("localizacao"));
            } else {
                Erro.setError("Impossivel");
            }
        } catch (Exception e) {
            Erro.setError(e.getMessage());
        }
    }

}
