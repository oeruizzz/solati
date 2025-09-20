# Etapa 1: build de Angular
FROM node:20 AS builder

WORKDIR /app

# Solo copiar archivos necesarios para instalar y compilar
COPY package.json ./
RUN npm install

COPY . .  # después de instalar
RUN npm run build --prod

# Etapa 2: servir con Nginx
FROM nginx:stable-alpine

COPY --from=builder /app/dist /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
