package main

import (
	"fmt"
	"unsafe"

	"golang.org/x/crypto/ssh"
)

func main() {
	value := 1
	fmt.Println(unsafe.Pointer(&value))
	config := &ssh.ClientConfig{HostKeyCallback: ssh.InsecureIgnoreHostKey()}
	fmt.Println(config)
}
