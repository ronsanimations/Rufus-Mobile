#include "scsi_bot.h"

int scsi_probe_fd(int fd, scsi_device_t *out_dev) {
    if (fd < 0 || !out_dev) return -1;
    out_dev->fd = fd;
    out_dev->block_size = 512;
    out_dev->block_count = 0;
    // TODO: Wire USB Bulk-Only Transport CBW/CSW + SCSI INQUIRY / READ CAPACITY (10/16)
    return 0;
}

int scsi_write_blocks(scsi_device_t *dev, uint64_t lba, const uint8_t *buf, uint32_t block_count) {
    (void)lba;
    if (!dev || dev->fd < 0 || !buf || block_count == 0) return -1;
    // TODO: Wire SCSI WRITE(10) bulk-out transfer
    return 0;
}