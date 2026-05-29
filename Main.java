package PrimeiroEx;
/*Exercicio 1 - Minha primeira Thread
Crie uma classe Saudacao que estenda Thread.
No metodo run(), imprima 5 vezes a mensagem 'Ola do Thread X!' (use o nome da Thread com getName()).
No main(), crie duas instancias de Saudacao com nomes diferentes e inicie ambas com start().
Execute o programa 3 vezes e observe se a ordem das mensagens muda.
💡 Dica: Use setName("Nome") antes de chamar start() para dar nome a cada Thread.

Autor: Maria Elisiane
*/


public class Main {
    public static void main(String[] args) {
        Saudacao s1 = new Saudacao();
        s1.setName("Thread 1");
        Saudacao s2 = new Saudacao();
        s2.setName("Thread 2");


        s1.start();
        s2.start();

    }
}
