#include <stdio.h>
#include <stdlib.h>

int pgcd_recursive(int a, int b){
	int temp=0;
	int pgcd;
	// Condition d'arret
	if (b == 0)
	{
		return a;
	}

	if (a >= b)
	{
		return pgcd_recursive(a-b, b);
	}

	if (a < b)
	{
		return pgcd_recursive(b,a);
	}

	if (a >= b)
	{
		for (int i = 1; i <= a; ++i)
		{
			if (i%a == 0)
			{
				if (i > temp)
				{
					temp = i;
					if (temp % b == 0)
					{
						pgcd = temp;
					}
					return pgcd;
				}
			}
		}

	}

	if (a < b)
	{
		for (int i = 1; i <= b; ++i)
		{
			if (i%b == 0)
			{
				if (i > temp)
				{
					temp = i;
					if (temp % a == 0)
					{
						pgcd = temp;
					}
					return pgcd;
				}
			}
		}

	}

}

int pgcd_non_recursive(int a, int b){
	int temp=0;
	int pgcd=0;
	if (a >= b)
	{
		for (int i = 1; i <= a; ++i)
		{
			if (i%a == 0)
			{
				if (i > temp)
				{
					temp = i;
					if (temp % b == 0)
					{
						pgcd = b;
					}
				}
			}
		}
	}else{
		for (int i = 1; i <= b; ++i)
		{
			if (i%b == 0)
			{
				if (i > temp)
				{
					temp = i;
					printf("%d\n", temp);
					if (temp % a == 0)
					{
						pgcd = a;
					}
				}
			}
		}
	}

	
	return pgcd;

	


}


int main(int argc, char const *argv[])
{
	printf("%d\n", pgcd_recursive(160,20));		
	printf("%d\n", pgcd_non_recursive(160, 20));
	
	return 0;
}