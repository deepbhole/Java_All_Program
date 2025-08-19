package day12_PolymEncap;

public class ConstOverloading {
	
	double width,height,depth;
	
	ConstOverloading()
	{
		width=0;
		height=0;
		depth=0;
	}
	ConstOverloading(double w, double h, double d)
	{
		width=w;
		height=h;
		depth=d;
	}
	ConstOverloading(double len)
	{
		width=height=depth=len;
	}
	
	double Volume()
	{
	   double  vol;
		//vol=width*height*depth;
		System.out.println(vol=width*height*depth);
		return vol;
	}
	
	public static void main(String[] args)
	{
		//ConstOverloading co = new ConstOverloading();
		//ConstOverloading co = new ConstOverloading(10.5,15.5,5.0);
		ConstOverloading co = new ConstOverloading(15.5);
		co.Volume();
	}

}
