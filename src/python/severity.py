import random
import subprocess


def run_command(cmd):
    return subprocess.run(cmd, shell=True)


def open_command(cmd):
    return subprocess.Popen(cmd, shell=True)


def session_code():
    return random.randint(1000, 9999)


def start_worker(launcher, cmd):
    return launcher(cmd, shell=True)
