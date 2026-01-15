package model.services;

import java.time.LocalDate;

import model.entities.Contract;


public class ContractService {
	
	private OnlinePaymentService onlinePaymentService;
	
	public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}
		
	public void processContract(Contract contract, Integer mounths) {
		for (int i = 0;i<mounths;i++) {
			LocalDate dataDoContrato = contract.getDate().plusMonths(i);
			Double value = contract.getTotalValue() / mounths; 
			
			contract.addinstaliment(dataDoContrato, onlinePaymentService.interest(value, i+1));
		}
	}

}
