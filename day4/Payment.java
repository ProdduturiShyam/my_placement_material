public class Payment {
	void pay(double amount) {
		System.out.println("Cash Payment");
		System.out.println("Amount = " + amount);
	}

	void pay(double amount, String upiId) {
		System.out.println("UPI Payment");
		System.out.println("Amount = " + amount);
		System.out.println("UPI ID = " + upiId);
	}

	void pay(double amount, long cardNumber) {
		System.out.println("Card Payment");
		System.out.println("Amount = " + amount);
		System.out.println("Card Number = " + cardNumber);
	}
}

class PaymentExample {
	public static void main(String[] args) {
		Payment payment = new Payment();

		payment.pay(500);
		System.out.println();

		payment.pay(10000, "arun@upi");
		System.out.println();

		payment.pay(2500, 1234567890123456L);
	}
}
