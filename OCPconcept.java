package p1;

class Cuboid
{
	public double length;
	public double breadth;
	public double height;
}

class Application
{
	public double get_total_volume(Cuboid[] geo_objects,Sphere[] s_geo_objects)
	{
		double vol_sum = 0;
		
		for (Cuboid geo_obj : geo_objects)
		{
			vol_sum += geo_obj.length * geo_obj.breadth * geo_obj.height;
		}
		for (Sphere geo_obj :  s_geo_objects)
		{
			vol_sum += (4 / 3) * Math.PI * geo_obj.radius * geo_obj.radius * geo_obj.radius;
		}
		  return vol_sum;
	}
}
class Sphere
{
	public double radius;
}

public class OCPconcept
{
	public static void main(String args[])
	{
		Cuboid cb1 = new Cuboid();
		// Custom entries
		cb1.length = 5;
		cb1.breadth = 10;
		cb1.height = 15;
		
		Cuboid cb2 = new Cuboid();
		
		// Custom entries
		cb2.length = 2;
		cb2.breadth = 4;
		cb2.height = 6;
		
		Cuboid cb3 = new Cuboid();
		
		// CUstom entries
		cb3.length = 3;
		cb3.breadth = 12;
		cb3.height = 15;
		
		Cuboid[] c_arr = new Cuboid[3];
		c_arr[0] = cb1;
		c_arr[1] = cb2;
		c_arr[2] = cb3;
		
		Sphere sp1 = new Sphere();
		sp1.radius = 5;
		
		//Initializing a sphere two as well as declaring
		// its dimension.
		Sphere sp2 = new Sphere();
		sp2.radius = 2;
		
		// Initializing a sphere three as well as declaring
		// its dimension.
		Sphere sp3 = new Sphere();
		sp3.radius = 3;
		
		// Initializing and declaring an array of spheres
		Sphere[] s_arr = new Sphere[3];
		s_arr[0] = sp1;
		s_arr[1] = sp2;
		s_arr[2] = sp3;
		
		Application app = new Application ();
		
		double vo1 = app.get_total_volume(c_arr,s_arr);
		
		System.out.println("The total volume is " + vol);
	}
}

		
		
		
		




