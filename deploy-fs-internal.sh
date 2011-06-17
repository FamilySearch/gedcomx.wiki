#!/bin/sh
rsync -rv --rsync-path='sudo -H -u fs rsync' $1 $2:$3