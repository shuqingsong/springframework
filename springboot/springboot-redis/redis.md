服务端：打开一个cmd窗口，使用cd命令切换目录到 
F:\Redis-x64-3.2.100运行redis-server.exe redis.conf
(如果下载的是Redis-x64-3.2.100版本，运行redis-server.exe redis.windows.conf）

客户端：这时候另启一个cmd窗口，原来的不要关闭，不然就无法访问服务端了。
切换到redis目录下运行redis-cli.exe -h 127.0.0.1 -p 6379

设置键值对 set myKey abc
取出键值对 get myKey