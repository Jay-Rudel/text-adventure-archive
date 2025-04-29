#include <stdio.h>
#include <sys/stat.h>
#include <stdlib.h>

void SaveToFile(int type){

}


void LoadFromFile(int type){

}

void CreateContentHolders(){
    const char *hostFolder = "Custom-Content";
    const char *mobs = "Custom-Content/Custom-Mobs";
    const char *armor = "Custom-Content/Custom-Equipment";

    if (mkdir(hostFolder, 0755) == 0 || mkdir(mobs, 0755) == 0 || mkdir(armor, 0755) == 0) {
        printf("Directory created successfully.\n");
    } else {
        perror("Error creating directory");
    }

    //Creating files
    char *fileArmor = "Custom-Armor.txt";
    char *fileWeapons = "Custom-Weapons.txt";
    char *fileBosses = "Custom-Bosses.txt";
    char *fileLow = "Custom-LowTier-Enemies.txt";
    char *fileMid = "Custom-MidTier-Enemies.txt";
    char *fileHigh = "Custom-HighTier-Enemies.txt";

    FILE *file = fopen(fileArmor, "w");
    fputs("Name | tests | lasts | asdfa | temp\n", file);
    fclose(file);
}

int main(){
    CreateContentHolders();
}