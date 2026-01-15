package model.services;


public class PaypalService implements OnlinePaymentService {
	
	public double paymentFee(Double amount , Integer mounths) {
		return amount += (amount * 0.01 * mounths);
	}
	
	public double interest(Double amout, Integer months) {
		double calculoJuros = paymentFee(amout,months);
		return calculoJuros + calculoJuros * 0.02;
	}

}
