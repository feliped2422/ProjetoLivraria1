import java.util.Scanner;

public class ProjetoLivraria{
    public static void main(String args[]){
        Scanner ler = new Scanner(System.in);
        System.out.printf("Digite 1 para comprar Harry potter  e a pedra filosofal ou Digite 2 para comprar É assim que acaba: " );
        int escolha = ler.nextInt();
        Livro livroEscolhido;

        Cliente cliente = new Cliente();
        cliente.verificarStatus();

        switch (escolha){
        case 1:
            livroEscolhido = new Livro();
            livroEscolhido.Titulo = " Harry potter e a pedra filosofal";
            livroEscolhido.numeroPaginas = 304;
            livroEscolhido.anoPublicacao = 1997;
            livroEscolhido.preco = 45.90;
            break;

        case 2:
            livroEscolhido = new Livro();
            livroEscolhido.Titulo = " É assim que acaba";
            livroEscolhido.numeroPaginas = 368;
            livroEscolhido.anoPublicacao = 2016;
            livroEscolhido.preco = 49.80;
            break;

            default:
                System.out.println("Opção Inválida");
                return;
        }
        System.out.println("Titulo"+ livroEscolhido.Titulo);
        System.out.println("Numero da Pag. "+ livroEscolhido.numeroPaginas);
        System.out.println("Ano Pub. "+ livroEscolhido.anoPublicacao);
        System.out.println("Preco " + livroEscolhido.preco);

        livroEscolhido.cadastrar();
        double Frete = livroEscolhido.calcFrete("Qual o seu CEP: ");
        double cep = ler.nextDouble();
        System.out.printf("Frete R$ %.2f", Frete);

        }

}
class Livro {
    String Titulo;
    int numeroPaginas;
    int anoPublicacao;
    double preco;
    void cadastrar(){
        System.out.println("cadastrando no banco de dados");
    }
    double calcFrete(String cep){
        System.out.println("Calculando frete para CEP "+ cep);
        double valorFrete = 12.50;
        return valorFrete;

    }
    }

class Cliente {
    public void verificarStatus() {

        Scanner ler = new Scanner(System.in);
        System.out.println("Digite se você é: afiliado, visitante ou funcionário");
        String status = ler.nextLine();

        switch (status.toLowerCase()) {
            case "afiliado":
                System.out.println("Você tem 15% de desconto!");
                break;
            case "visitante":
                System.out.println("Seja bem-vindo! Cadastre-se para benefícios.");
                break;
            case "funcionario":
                System.out.println("Acesso liberado ao sistema interno.");
                break;
            default:
                System.out.println("Status não reconhecido.");
        }
    }
}







