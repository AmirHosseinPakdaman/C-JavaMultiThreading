#include<stdio.h>
#include<stdlib.h>
#include<unistd.h>
#include<pthread.h>
void *threadfunction(void *vargp)
{
	printf("this is thread funciton\n");
	return NULL;
}
int main()
{
	printf("this is main thread\n");	
	pthread_t thread_id;
	pthread_create(&thread_id,NULL,threadfunction,NULL);
	pthread_join(thread_id,NULL);
	getchar();
	return 0;
}
