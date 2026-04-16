//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws IOException {

    // Exemplo.
    Path caminho = Path.of("C:/Users/58045149892/Desktop/Batata.txt");

    try {
        Files.lines(caminho)
                .forEach(System.out::println);
    } catch (Exception e){
        IO.println("Arquivo não encontrado");
    }

    // Execicio, simles.
    try {
        Scanner sc = new Scanner(System.in);

        IO.println("Digite sua primeira nota: ");
        double nota1 = sc.nextDouble();
        IO.println("Digite sua segunda nota: ");
        double nota2 = sc.nextDouble();

        double media = (nota1 + nota2) / 2;

        if (media >= 10 ){
            IO.println("Sua nota foi ótima: " + media);
        } else if (media >= 5) {
            IO.println("Sua nota foi média: " + media);
        } else {
            IO.println("Sua nota foi abaixo da média: " + media);
        }
    } catch (Exception e){
        IO.println("Por favo digite so números não coloque letras na sua nota!");
    }

}
