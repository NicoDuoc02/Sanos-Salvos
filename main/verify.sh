#!/bin/bash
# Script de verificación - Sanos & Salvos

echo "🔍 Verificando estructura del proyecto Sanos & Salvos..."
echo ""

# Verificar archivos principales
echo "✅ Archivos Java:"
find . -name "*.java" -type f | wc -l

echo "✅ Templates HTML:"
find ./src/main/resources/templates -name "*.html" -type f | wc -l

echo "✅ Archivos CSS:"
find ./src/main/resources/static -name "*.css" -type f | wc -l

echo "✅ Archivos JavaScript:"
find ./src/main/resources/static/js -name "*.js" -type f | wc -l

echo ""
echo "📂 Estructura de carpetas:"
echo ""
echo "main/src/main/java/cl/sanosalvo/main/"
ls -la src/main/java/cl/sanosalvo/main/ 2>/dev/null | grep "^d" | awk '{print "  - " $NF}'

echo ""
echo "main/src/main/resources/templates/"
ls -la src/main/resources/templates/ 2>/dev/null | grep "^d" | awk '{print "  - " $NF}'

echo ""
echo "✅ Archivos de Configuración:"
ls -la *.properties 2>/dev/null | awk '{print "  - " $NF}' | grep -v "^  -$"

echo ""
echo "✅ Archivos Docker:"
ls -la Dockerfile .dockerignore docker-compose.yml 2>/dev/null | awk '{print "  - " $NF}' | grep -v "^  -$"

echo ""
echo "📚 Documentación:"
ls -la ../*.md 2>/dev/null | awk '{print "  - " $NF}' | grep -v "^  -$"

echo ""
echo "✅ pom.xml:"
ls -la pom.xml 2>/dev/null | awk '{print "  - " $NF}'

echo ""
echo "🎉 Verificación completada!"
echo ""
echo "Próximo paso: mvn clean spring-boot:run"
