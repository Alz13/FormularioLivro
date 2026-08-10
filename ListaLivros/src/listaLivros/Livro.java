/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listaLivros;

/**
 *
 * @author Mauricio <- pegamo dele
 */
public class Livro {
private static String titulo;
private static String autor;
private static String editora;
private static String anoedicao;
private static String localizacao;

public Livro() {}
public static void setTitulo(String _titulo) {titulo=_titulo;}
public static void setAutor(String _autor) {autor=_autor;}
public static void setEditora(String _editora) {editora=_editora;}
public static void setAnoEdicao(String _anoedicao) {anoedicao = _anoedicao;}
public static void setLocalizacao(String _localizacao) {localizacao=_localizacao;}

public static String getTitulo() {return titulo;}
public static String getAutor() {return autor;}
public static String getEditora() {return editora;}
public static String getAnoEdicao() {return anoedicao;}
public static String getLocalizacao() {return localizacao;}    
}
