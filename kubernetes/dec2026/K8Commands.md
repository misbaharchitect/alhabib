

kubectl get nodes
kubectl get pods
kubectl get deployments

kubectl expose deployment mydeployment --type=LoadBalancer --port 8080
kubectl get svc

For minikube to access pod locally
minikube service mongo-deployment --url

------------------------------------------------------------------------------

### install hyperhit and minikube
`brew update`

`brew install hyperkit`

`brew install minikube`

`kubectl`

`minikube`

### create minikube cluster
minikube start --container-runtime=docker
Minikube's default container runtime is containerd (starting from Minikube v1.39.0).
Check Default Runtime in following command eg. I got containerd://2.3.4, so it's not docker.
If you get "docker://29.7.2" then it's docker.
kubectl get nodes -o wide
NAME       STATUS   ROLES           AGE   VERSION   INTERNAL-IP    EXTERNAL-IP   OS-IMAGE                         KERNEL-VERSION               CONTAINER-RUNTIME
minikube   Ready    control-plane   70d   v1.37.0   192.168.49.2   <none>        Debian GNU/Linux 12 (bookworm)   5.15.0-208-generic (amd64)   containerd://2.3.4



`minikube start --vm-driver=hyperkit`

`kubectl get nodes`

`minikube status`

`kubectl version`

### delete cluster and restart in debug mode
`minikube delete`

`minikube start --vm-driver=hyperkit --v=7 --alsologtostderr`

`minikube status`

### kubectl commands
`kubectl get nodes`

`kubectl get pod`

`kubectl get services`

`kubectl create deployment nginx-depl --image=nginx`

`kubectl get deployment`

`kubectl get replicaset`

`kubectl edit deployment nginx-depl`

### debugging
`kubectl logs {pod-name}`

`kubectl exec -it {pod-name} -- bin/bash`

### create mongo deployment
`kubectl create deployment mongo-depl --image=mongo`

`kubectl logs mongo-depl-{pod-name}`

`kubectl describe pod mongo-depl-{pod-name}`

### delete deployment, deltes pod also
`kubectl delete deployment mongo-depl`

`kubectl delete deployment nginx-depl`

### create or edit config file
`vim nginx-deployment.yaml`

`kubectl apply -f nginx-deployment.yaml`

`kubectl get pod`

`kubectl get deployment`

### delete with config
`kubectl delete -f nginx-deployment.yaml`

#Metrics

`kubectl top` The kubectl top command returns current CPU and memory usage for a cluster’s pods or nodes, or for a particular pod or node if specified.

### Debugging, logs, exec -it

kubectl logs mongo-deployment-5bcb964b5b-dvkwf
kubectl describe pod mongo-deployment-5bcb964b5b-dvkwf
kubectl exec -it mongo-deployment-5bcb964b5b-dvkwf -- /bin/bash


### Local Image, also set imagePullPolicy: Never in deployment.yml
minikube image ls

minikube image load <your-image-name>:<tag>
minikube image load k8demo:1.0

# Allow minikube to read our local docker repository
eval $(minikube docker-env)


k get all
k get pod --watch

# Laumches your pod in the browser directly
minikube service k8demo-service



