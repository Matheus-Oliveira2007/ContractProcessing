package model.services;

public interface OnlinePaymentService {
	double paymentFee(Double amount,Integer months);
	double interest(Double amount,Integer months);
}
