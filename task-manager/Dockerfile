FROM node:20 AS builder

WORKDIR /app

COPY package.json package-lock.json* ./
RUN npm install

COPY . .
RUN npm run build

RUN cp dist/task-manager/browser/index.csr.html dist/task-manager/browser/index.html

FROM nginx:stable-alpine

COPY --from=builder /app/dist/task-manager/browser /usr/share/nginx/html

COPY nginx.conf /etc/nginx/conf.d/default.conf

EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]