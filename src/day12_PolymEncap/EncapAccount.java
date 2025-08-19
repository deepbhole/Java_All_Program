package day12_PolymEncap;

public class EncapAccount 
{
	private int accno;
	private String name;
	private double amount;
		
	public int getAccno()
	{
		return accno;
	}
	public void setAccno(int accno)
	{
		this.accno = accno;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name = name;
	}
	public double getAmount()
	{
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}

	public static void main(String[] args)
	{
		EncapAccount acc = new EncapAccount();
		
		acc.setAccno(101);
		acc.setAmount(56000);
		acc.setName("Scott");
		System.out.println(acc.getAccno());
		System.out.println(acc.getAmount());
		System.out.println(acc.getName());
		

	}

}
