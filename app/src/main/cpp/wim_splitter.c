#include <stddef.h>
#include <stdint.h>

int plan_swm_chunks(uint64_t wim_bytes, uint64_t max_part_bytes, size_t *out_parts) {
    if (!out_parts || max_part_bytes == 0) return -1;
    *out_parts = (size_t)((wim_bytes + max_part_bytes - 1) / max_part_bytes);
    return 0;
}