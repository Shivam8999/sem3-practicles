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
