#include <stdint.h>

int write_protective_mbr_and_gpt(uint8_t *sector0, uint8_t *sector1, uint64_t total_sectors) {
    (void)total_sectors;
    if (!sector0 || !sector1) return -1;
    sector0[510] = 0x55;
    sector0[511] = 0xAA;
    return 0;
}