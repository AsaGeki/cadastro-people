package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.pessoas;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<pessoas> list = new ArrayList<>();

		System.out.print("Quantas Pessoas vão ser registradas? ");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 1; i <= n; i++) {
			System.out.println();
			System.out.printf("Pessoa N°%d:\n", i);
			System.out.print("ID: ");
			Integer id = sc.nextInt();
			sc.nextLine();
			System.out.print("Nome: ");
			String nome = sc.nextLine();
			System.out.print("Salário: ");
			Double salario = sc.nextDouble();
			list.add(new pessoas(nome, id, salario));
		}
		System.out.print("Digite o id de quem vai ganhar aumento: ");
		int premiado = sc.nextInt();
		sc.nextLine();

		Integer pose = position(list, premiado);
		while (pose == null) {
			System.out.println("Esse id não existe!");
			System.out.print("Digite o id de quem vai ganhar aumento: ");
			premiado = sc.nextInt();
			pose = position(list, premiado);
		}
		System.out.print("Digitem a porcentagem do aumento: ");
		double aumento = sc.nextDouble();

		list.get(pose).aumentarSalario(aumento);

		System.out.println("Lista de Pessoas:");

		for (int i = 0; i < list.size(); i++) {
			System.out.printf("%d, %s, %.2f", list.get(i).getId(), list.get(i).getNome(), list.get(i).getSalario());
		}

		System.out.println("\nFIM.");
		sc.close();
	}

	public static Integer position(List<pessoas> list, int id) {
		for (int i = 0; i < list.size(); i++) {
			if (list.get(i).getId() == id) {
				return i;
			}
		}
		return null;
	}

}
