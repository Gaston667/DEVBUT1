#include <stdio.h>
#include <stdlib.h>



int main(int argc, char const *argv[])
{
	for (int i = 2025; i < 20025; ++i)
	{
		if (i%13 == 0)
		{
			printf(">%d\n", i);
		}
	}
	
	return 0;
}