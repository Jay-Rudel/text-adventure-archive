#include <stdio.h>
#include <sys/stat.h>
#include <stdlib.h>

void SaveToFile(int type){

}


void LoadFromFile(int type){

}
void createFolders(){
    const char *hostFolder = "Custom-Content";
    const char *mobs = "Custom-Content/Custom-Mobs";
    const char *armor = "Custom-Content/Custom-Equipment";

    mkdir(hostFolder, 0755);
    mkdir(mobs, 0755);
    mkdir(armor, 0755);
}
void CreateContentHolders(){
    createFolders();

    //Creating files
    char *fileArmor = "Custom-Content/Custom-Equipment/Custom-Armor.csv";
    char *fileWeapons = "Custom-Content/Custom-Equipment/Custom-Weapons.txt";
    char *fileBosses = "Custom-Content/Custom-Mobs/Custom-Bosses.txt";
    char *fileLow = "Custom-Content/Custom-Mobs/Custom-LowTier-Enemies.txt";
    char *fileMid = "Custom-Content/Custom-Mobs/Custom-MidTier-Enemies.txt";
    char *fileHigh = "Custom-Content/Custom-Mobs/Custom-HighTier-Enemies.txt";

    FILE *file = fopen(fileArmor, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    FILE *file = fopen(fileWeapons, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    FILE *file = fopen(fileBosses, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    FILE *file = fopen(fileLow, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    FILE *file = fopen(fileMid, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    FILE *file = fopen(fileHigh, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);
}

int main(){
    CreateContentHolders();
}