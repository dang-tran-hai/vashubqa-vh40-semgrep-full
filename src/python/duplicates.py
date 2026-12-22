import hashlib


def first(data):
    return hashlib.md5(data)


def second(data):
    return hashlib.md5(data)


def same_line(a, b):
    return hashlib.md5(a), hashlib.md5(b)
