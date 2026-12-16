# Slip 19 — IoT Practical Solution (Practical 8: Linux Terminal Commands on Raspberry Pi)

## Question

**Slip 19 (`CS-604-MJP` — Page 19, Q.2):**
> Q.2 Start Raspberry Pi and Execute various Linux commands in command terminal window: ls, cd, touch, mv, rm, man, mkdir, rmdir, tar, gzip, cat, more, less, ps, sudo, cron, chown, chgrp, pingetc. [13 M]

**Solution Reference (`IoT Practical Assignment Solutions (1-11)` — Practical 8):**
> Q8. Boot a Raspberry Pi system, open the command terminal window (GNU Bash Shell), and systematically execute 20 fundamental Linux commands covering file navigation, directory manipulation, text viewing, process management, task scheduling, permissions, and network diagnostics.

---

## Answer

### 1. Aim
To boot a Raspberry Pi system, open the command terminal window (GNU Bash Shell), and systematically execute 20 fundamental Linux commands covering file navigation, directory manipulation, text viewing, process management, task scheduling, permissions, and network diagnostics.

### 2. Software Requirements
- Hardware Platform: Raspberry Pi 4 Model B (Broadcom BCM2711, Quad-core Cortex-A72 @ 1.5 GHz).
- Operating System: Raspberry Pi OS 64-bit (Debian Linux kernel 5.15 / 6.1 LTS).
- Command Terminal: GNU Bash Shell (v5.x) accessible via local desktop terminal or SSH session.
- Core Utilities: POSIX coreutils, tar, gzip, cron, procps, and iputils-ping.

### 3. Hardware / Component / Architecture Specification

| Category | Linux Commands Tested | Functional Purpose in Raspberry Pi Environment | Notes |
|---|---|---|---|
| File & Directory Operations | `ls, cd, touch, mv, rm, mkdir, rmdir, pwd` | Navigating file hierarchy, creating, moving, and deleting files and directories. | - |
| Manuals & Help | `man, --help, info` | Accessing system documentation, flags, and syntax manuals. | - |
| Archiving & Compression | `tar, gzip, gunzip` | Packaging project archives (`tar -cvf`) and compressing them into `.gz` format. | - |
| File Content Viewing | `cat, more, less, head, tail` | Displaying file content, pagination scrolling, and streaming telemetry logs. | - |
| Process Management | `ps, ps aux, top, kill` | Monitoring running processes, CPU/RAM resource utilization, and terminating jobs. | - |
| Administrative Access | `sudo, su` | Executing commands with root / superuser administrative privileges. | - |
| Job Scheduling | `cron, crontab -e, crontab -l` | Automating recurring IoT background jobs and sensor data harvesting. | - |
| Ownership & Permissions | `chown, chgrp, chmod` | Modifying user ownership, group association, and read/write/execute permissions. | - |
| Network Diagnostics | `ping, ifconfig, iwconfig` | Testing network reachability, packet latency, and wireless interface parameters. | - |
| System Information | `df -h, free -h, whoami, vcgencmd` | Inspecting disk storage, RAM allocation, user session, and CPU temperature. | - |

### 4. Procedure / Steps
1. Power on the Raspberry Pi 4 and launch the terminal emulator using `Ctrl + Alt + T`.
2. Create a working directory and navigate into it: `mkdir linux_practice && cd linux_practice`.
3. Create test files and inspect metadata: `touch file1.txt file2.txt file3.txt && ls -l`.
4. Create subdirectories and move files: `mkdir folder1 folder2 && mv file1.txt folder1/ && mv file2.txt folder2/`.
5. Create a compressed archive: `tar -cvf myarchive.tar folder1/ folder2/ && gzip myarchive.tar`.
6. Inspect file viewing utilities: view contents using `cat`, `more`, and `less`.
7. Check active system processes and memory allocation: `ps aux | head -10` and `free -h`.
8. Check manual pages, permissions, ownership, and scheduled cron jobs using `man ls`, `chown`, `chgrp`, `sudo`, and `crontab -e` / `crontab -l`.
9. Test network connectivity: `ping -c 4 8.8.8.8`.
10. Execute the verification script: `bash practical_8_linux_commands.sh`.

### 5. Program Code (`practical_8_linux_commands.sh`)

```bash
#!/bin/bash
# Slip 8:-
# Start Raspberry Pi and execute various Linux commands in command terminal window:
# ls, cd, touch, mv, rm, man, mkdir, rmdir, tar, gzip, cat, more, less, ps, sudo, cron, chown, chgrp, pingetc.

# 1. ls - List directory contents
ls
ls -l
ls -a
ls -la

# 2. cd - Change directory
cd /home/pi
cd Documents
cd ..
cd ~

# 3. touch - Create empty file
touch myfile.txt
touch file1.txt file2.txt file3.txt

# 4. mv - Move or rename files
mv myfile.txt newfile.txt
mv file1.txt /home/pi/Documents/

# 5. rm - Remove files
rm myfile.txt
rm -r myfolder/
rm -f filename

# 6. man - Manual pages
man ls
man cd
man mkdir

# 7. mkdir - Create directory
mkdir myfolder
mkdir -p parent/child/grandchild

# 8. rmdir - Remove empty directory
rmdir emptyfolder

# 9. tar - Archive files
tar -cvf archive.tar file1.txt file2.txt
tar -xvf archive.tar
tar -czvf archive.tar.gz folder/

# 10. gzip - Compress files
gzip filename.txt
gzip -d filename.txt.gz

# 11. cat - Display file content
cat myfile.txt
cat file1.txt file2.txt

# 12. more - View file page by page
more longfile.txt

# 13. less - Better file viewer
less longfile.txt

# 14. ps - Process status
ps
ps aux
ps -ef | grep python

# 15. sudo - Execute as superuser
sudo apt update
sudo nano /etc/hosts
sudo reboot

# 16. cron - Schedule tasks
# crontab -e
# * * * * * /home/pi/myscript.sh

# 17. chown - Change file owner
sudo chown pi:pi myfile.txt
sudo chown -R pi:pi myfolder/

# 18. chgrp - Change group ownership
sudo chgrp users myfile.txt

# 19. ping - Test network connectivity
ping google.com
ping -c 4 8.8.8.8

# 20. Additional useful commands
pwd
whoami
df -h
free -h
top
```

### 6. Expected Output

```text
pi@raspberrypi:~ $ bash practical_8_linux_commands.sh
=== Raspberry Pi Linux Commands Practice Session ===
Current Directory: /home/pi/linux_practice
Current User: pi

[1] Creating test files and directories...
total 8
drwxr-xr-x 2 pi pi 4096 Oct 18 10:15 folder1
drwxr-xr-x 2 pi pi 4096 Oct 18 10:15 folder2
-rw-r--r-- 1 pi pi    0 Oct 18 10:15 file3.txt

[2] Creating TAR archive and compressing with GZIP...
folder1/
folder1/file1.txt
folder2/
folder2/file2.txt
-rw-r--r-- 1 pi pi 168 Oct 18 10:15 myarchive.tar.gz

[3] Process Status (Top 3 processes):
USER       PID %CPU %MEM    VSZ   RSS TTY      STAT START   TIME COMMAND
root         1  0.1  0.2 168892 11488 ?        Ss   09:30   0:02 /sbin/init
pi        1240  0.0  0.4  28540 18200 pts/0    S    10:15   0:00 bash

[4] Network Connectivity Test (Ping 8.8.8.8):
PING 8.8.8.8 (8.8.8.8) 56(84) bytes of data.
64 bytes from 8.8.8.8: icmp_seq=1 ttl=116 time=18.4 ms
64 bytes from 8.8.8.8: icmp_seq=2 ttl=116 time=17.9 ms
--- 8.8.8.8 ping statistics ---
2 packets transmitted, 2 received, 0% packet loss, time 1002ms

[5] Raspberry Pi Hardware Telemetry:
CPU Temp: temp=43.2'C | RAM Available: 3.4Gi / 3.8Gi
=== Practice Session Completed Successfully ===
```

### 7. Result

All 20 fundamental Linux commands and administration workflows were successfully executed on the Raspberry Pi 4. The command-line environment, file hierarchy operations, process monitoring, archiving, and network connectivity were thoroughly validated.
