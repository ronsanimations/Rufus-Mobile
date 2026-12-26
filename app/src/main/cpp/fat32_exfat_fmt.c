#include <stdint.h>

int init_fat32_boot_sector(uint8_t *boot_sector, uint64_t total_sectors) {
    (void)total_sectors;
    if (!boot_sector) return -1;
    boot_sector[510] = 0x55;
    boot_sector[511] = 0xAA;
    return 0;
}