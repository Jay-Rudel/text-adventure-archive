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
    char *fileWeapons = "Custom-Content/Custom-Equipment/Custom-Weapons.csv";
    char *fileBosses = "Custom-Content/Custom-Mobs/Custom-Bosses.csv";
    char *fileLow = "Custom-Content/Custom-Mobs/Custom-LowTier-Enemies.csv";
    char *fileMid = "Custom-Content/Custom-Mobs/Custom-MidTier-Enemies.csv";
    char *fileHigh = "Custom-Content/Custom-Mobs/Custom-HighTier-Enemies.csv";

    FILE *file = fopen(fileArmor, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    file = fopen(fileWeapons, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    file = fopen(fileBosses, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    file = fopen(fileLow, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    file = fopen(fileMid, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);

    file = fopen(fileHigh, "w");
    fputs("Name\t|\tType\t|\tHealth\t|\tasdfa\t|\ttemp\n", file);
    fclose(file);
}

int main(){
    CreateContentHolders();
}