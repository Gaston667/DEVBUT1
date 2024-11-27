// 27/09/2024 Diallo Algassimou pellel
#include <stdlib.h>
#include <stdio.h>
#include <time.h>
#include <sys/types.h>
#include <pwd.h>

// Fonction qui gère l'exo date 
void date(){
	time_t TimeNaturelleEnS=time(NULL);
	struct tm * dateEnDDMMYY = localtime(&TimeNaturelleEnS);
	printf("Date: %d-%d-%d\nheure: %d:%d:%d\nsemaine: %d\nle %de\n",  dateEnDDMMYY -> tm_year + 1900,dateEnDDMMYY -> tm_mon + 1,dateEnDDMMYY -> tm_mday, dateEnDDMMYY->tm_hour,dateEnDDMMYY -> tm_min,dateEnDDMMYY->tm_sec, dateEnDDMMYY->tm_wday,dateEnDDMMYY->tm_yday + 1);
}

void Tailles(){
	struct enregistrements_char
	{
		char x;
		int y;
		char z;
	};

	typedef struct enregistrements_char en_char;

	en_char enreg = {'a', 2, 'c'};
	printf("Tailles %d\n", sizeof(enreg));
}

void uid(){
	char* username = "dialloa";
	struct passwd * retourGet = getpwnam(username);
	printf("l'UID de %s est %d\n", username,retourGet->pw_uid);
}


void Complexes(){
	struct complexe{
		int x;
		int y;
	};
	typedef struct complexe com;

	
}

int main(int argc, char const *argv[])
{
	//Date
		//date();
	//Tailles.
		//Tailles();
	//numeros:
		//uid();
	//Complexes:
		Complexes()
	
	return 0;
}

//struct passwd {
 //              char   *pw_name;       /* username */
//               char   *pw_passwd;     /* user password */
//               uid_t   pw_uid;        /* user ID */
 //              gid_t   pw_gid;        /* group ID */
 //              char   *pw_gecos;      /* user information */
  //             char   *pw_dir;        /* home directory */
  //            char   *pw_shell;      /* shell program */
  //         };
//