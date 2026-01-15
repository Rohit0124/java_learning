package JavaPackage;

class TxNotSupportedException extends Exception
{
   public TxNotSupportedException(String msg)
   {
	   super(msg);
   }
}
	
	
class ExceptionCustomized_1
{
	static int totalBalance=10000;
	public static void withdraw(int req_amm)
	{
		if(req_amm>totalBalance)
		{
			try
			{
				throw new TxNotSupportedException("TxNotSupportedException Aaya");
			}
			catch(TxNotSupportedException e) {e.printStackTrace();}
		}else
		{
			System.out.println("withdraw successful.....");
		}
	}
	public static void main(String[]args)
	{
		withdraw(50000);
	}
}


