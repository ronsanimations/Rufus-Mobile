#ifndef RUFUS_SCSI_BOT_H
#define RUFUS_SCSI_BOT_H

#include <stdint.h>

typedef struct {
    int fd;
    uint32_t block_size;
    uint64_t block_count;
} scsi_device_t;

int scsi_probe_fd(int fd, scsi_device_t *out_dev);
int scsi_write_blocks(scsi_device_t *dev, uint64_t lba, const uint8_t *buf, uint32_t block_count);

#endif