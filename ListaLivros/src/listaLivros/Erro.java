/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package listaLivros;

/**
 *
 * @author aluno
 */
public class Erro {
    private static String Msg;
    private static Boolean Erro;
    
    public static void setError(Boolean _erro)
    {Erro = _erro;}
    
    public static void setError(String _msg){
        Erro = true;
        Msg = _msg;
    }
    
    public static Boolean getError(){ return Erro; }
    public static String getMsg(){ return Msg; }
}
