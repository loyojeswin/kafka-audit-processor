#!/bin/bash

# Build All Services Script for Kafka Audit Processor
# This script builds all audit processor services and clients

echo "🏗️  Building all Kafka audit processor services..."

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${GREEN}[INFO]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARN]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    print_error "Maven is not installed or not in PATH"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    print_error "Java is not installed or not in PATH"
    exit 1
fi

# Get script directory
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
PROJECT_ROOT="$(dirname "$SCRIPT_DIR")"

print_status "Project root: $PROJECT_ROOT"

# Array of services and clients to build
services=(
    "services/branch-audit-processor"
)

clients=(
    "clients/test-data-producer"
)

# Build services
for service in "${services[@]}"; do
    service_path="$PROJECT_ROOT/$service"
    
    if [ ! -d "$service_path" ]; then
        print_warning "Service directory not found: $service_path"
        continue
    fi
    
    print_status "Building service: $service"
    
    cd "$service_path"
    
    # Clean and compile
    if mvn clean compile; then
        print_status "✅ Successfully compiled $service"
    else
        print_error "❌ Failed to compile $service"
        exit 1
    fi
    
    # Run tests
    if mvn test; then
        print_status "✅ Tests passed for $service"
    else
        print_warning "⚠️  Tests failed for $service (continuing build)"
    fi
    
    # Package
    if mvn package -DskipTests; then
        print_status "✅ Successfully packaged $service"
    else
        print_error "❌ Failed to package $service"
        exit 1
    fi
done

# Build clients
for client in "${clients[@]}"; do
    client_path="$PROJECT_ROOT/$client"
    
    if [ ! -d "$client_path" ]; then
        print_warning "Client directory not found: $client_path"
        continue
    fi
    
    print_status "Building client: $client"
    
    cd "$client_path"
    
    # Clean and compile
    if mvn clean compile; then
        print_status "✅ Successfully compiled $client"
    else
        print_error "❌ Failed to compile $client"
        exit 1
    fi
    
    # Run tests
    if mvn test; then
        print_status "✅ Tests passed for $client"
    else
        print_warning "⚠️  Tests failed for $client (continuing build)"
    fi
    
    # Package
    if mvn package -DskipTests; then
        print_status "✅ Successfully packaged $client"
    else
        print_error "❌ Failed to package $client"
        exit 1
    fi
done

print_status "🎉 All audit processor services and clients built successfully!"

# Return to project root
cd "$PROJECT_ROOT"

print_status "Build artifacts location:"
all_components=("${services[@]}" "${clients[@]}")
for component in "${all_components[@]}"; do
    component_path="$PROJECT_ROOT/$component"
    if [ -d "$component_path" ]; then
        jar_file=$(find "$component_path/target" -name "*.jar" -not -name "*-sources.jar" | head -1)
        if [ ! -z "$jar_file" ]; then
            echo "  - $component: $jar_file"
        fi
    fi
done

print_status "🚀 To run services:"
echo "  Services: ./scripts/run-services.sh"
echo "  Clients: ./scripts/run-clients.sh"
echo "  All: docker-compose up -d"
