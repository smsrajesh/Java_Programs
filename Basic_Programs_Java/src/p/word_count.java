package p;

public class word_count {

	public static void main(String[] args) 
	{
		String s="you are not brave men are brave";
		String t[]=s.split(" ");
		System.out.println(t);
		int f[]=new int[t.length];
		for(int i=0;i<t.length;i++)
		{
			int c=0;
			for(int j=0;j<t.length;j++)
			{
				if(t[i].equals(t[j]))
				{
					c++;
				}
			}
			f[i]=c;
		}
		for(int i=0;i<t.length;i++)
		{
			System.out.println(t[i]+" "+f[i]);
		}
	}

}
