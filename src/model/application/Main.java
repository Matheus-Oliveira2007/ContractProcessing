package model.application;



import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.services.ContractService;
import model.services.PaypalService;

public class Main {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre os Dados do Contrato:");
		
		System.out.print("Numero: ");
		int numberContract = sc.nextInt();
		sc.nextLine();
		System.out.print("Data (dd/MM/yyyy): ");
		LocalDate date = LocalDate.parse(sc.nextLine(),fmt);
		System.out.print("Valor do Contrato: ");
		double valueContract = sc.nextDouble();
		System.out.print("Entre com o numero de Parcelas: ");
		int instaliment = sc.nextInt();
		
		Contract contract = new Contract(numberContract, date, valueContract);
		
		ContractService service = new ContractService(new PaypalService());
		
		service.processContract(contract, instaliment);
		System.out.println("Parselas: ");
		System.out.println(contract);
		
		
		

	}

}
