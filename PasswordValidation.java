import java.util.Scanner;

public class PasswordValidation {

    /*
     * Validação de senha
        * A senha deve conter no mínimo 5 caracteres, pelo menos uma letra e um número.
        * Exemplo de senha válida: "abcde1"
        * Exemplo de senha inválida: "abc" (muito curta), "abcdef" (sem número), "12345" (sem letra)
     */

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Iniciando");
        System.out.println("Informe a senha:");
        String senha = scanner.nextLine();

        if(senha.length() >= 5){

            Boolean temLetra = false;
            Boolean temNumero = false;

            char[] caracteres = senha.toCharArray();
            
            for(char c : caracteres){
                if(c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z'){
                    temLetra = true;
                }

                if(c >= '0' && c <= '9'){
                    temNumero = true;
                }
                
                if(temLetra && temNumero){
                    System.out.println("Senha válida");
                    break;
                }
            }
        } else {
            System.out.println("Senha inválida");
        }
    }
}